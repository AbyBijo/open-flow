cmake_minimum_required(VERSION 3.22.1)
project(openflow_whisper)

include(FetchContent)

# whisper.cpp is fetched when the app builds, so the repo stays small.
# Only the library is built — no examples, tests or server.
set(WHISPER_BUILD_EXAMPLES OFF CACHE BOOL "" FORCE)
set(WHISPER_BUILD_TESTS OFF CACHE BOOL "" FORCE)
set(WHISPER_BUILD_SERVER OFF CACHE BOOL "" FORCE)
# Never let ggml optimise for the build machine: this is a cross
# build for three ABIs, and -march=native would be wrong (or fatal)
# on every one of them. Per-ABI flags are set explicitly below.
set(GGML_NATIVE OFF CACHE BOOL "" FORCE)

# The native engine must never run unoptimised. CI builds a Debug APK,
# and Debug defaults to -O0 — which made on-device dictation 5-10x
# slower than the same model in an optimised build (openWispr forces
# -O3 + -march=armv8.2-a+fp16 + -flto). So full optimisation is forced
# here for EVERY build type, including Debug, on every target built
# from this file (whisper.cpp, ggml and our JNI bridge). The per-config
# flags are appended after the generic ones, so Debug's default -O0
# would win over -O3 above — they are overridden explicitly below.
# Architecture flags are strictly per ABI — no flag may leak to an
# ABI it does not belong to (an ARM -march in an x86_64 build, or
# -mfpu in an arm64 build, fails the compile or worse).
if (ANDROID_ABI STREQUAL "arm64-v8a")
    # The measured on-device configuration: FP16 vector arithmetic is
    # what makes ggml fast on modern phone cores.
    set(OPENFLOW_OPT_FLAGS "-O3 -march=armv8.2-a+fp16 -flto")
elseif (ANDROID_ABI STREQUAL "armeabi-v7a")
    # 32-bit ARM: NEON is present on effectively every phone that
    # runs Android 8+ (minSdk 26), and ggml needs it for its
    # vectorised kernels; without it on-device Whisper is scalar and
    # painfully slow. softfp matches the Android ARM32 ABI.
    set(OPENFLOW_OPT_FLAGS "-O3 -mfpu=neon-vfpv4 -mfloat-abi=softfp -flto")
elseif (ANDROID_ABI STREQUAL "x86_64")
    # Android's x86_64 baseline (SSE4.2 + POPCNT, guaranteed by the
    # ABI). ggml adds its own AVX2/FMA/F16C kernels on top where the
    # emulator host supports them.
    set(OPENFLOW_OPT_FLAGS "-O3 -march=x86-64-v2 -flto")
else()
    set(OPENFLOW_OPT_FLAGS "-O3 -flto")
endif()
set(CMAKE_C_FLAGS "${CMAKE_C_FLAGS} ${OPENFLOW_OPT_FLAGS} -fvisibility=hidden -ffunction-sections -fdata-sections")
set(CMAKE_CXX_FLAGS "${CMAKE_CXX_FLAGS} ${OPENFLOW_OPT_FLAGS} -fvisibility=hidden -fvisibility-inlines-hidden -ffunction-sections -fdata-sections")
set(CMAKE_C_FLAGS_DEBUG "-O3 -g")
set(CMAKE_C_FLAGS_RELEASE "-O3 -DNDEBUG")
set(CMAKE_C_FLAGS_RELWITHDEBINFO "-O3 -g -DNDEBUG")
set(CMAKE_CXX_FLAGS_DEBUG "-O3 -g")
set(CMAKE_CXX_FLAGS_RELEASE "-O3 -DNDEBUG")
set(CMAKE_CXX_FLAGS_RELWITHDEBINFO "-O3 -g -DNDEBUG")
set(CMAKE_SHARED_LINKER_FLAGS "${CMAKE_SHARED_LINKER_FLAGS} -flto -Wl,--gc-sections -Wl,--exclude-libs,ALL")

FetchContent_Declare(
    whisper
    GIT_REPOSITORY https://github.com/ggerganov/whisper.cpp.git
    GIT_TAG v1.7.5
    GIT_SHALLOW TRUE
)
FetchContent_MakeAvailable(whisper)

add_library(openflow_whisper SHARED whisper_jni.cpp)
target_link_libraries(openflow_whisper PRIVATE whisper)
