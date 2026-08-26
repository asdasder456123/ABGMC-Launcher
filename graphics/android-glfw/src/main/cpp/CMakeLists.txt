cmake_minimum_required(VERSION 3.22)

project(abgmc_android_glfw LANGUAGES C CXX)

set(CMAKE_CXX_STANDARD 17)
set(CMAKE_CXX_STANDARD_REQUIRED ON)

add_library(abgmc_android_glfw SHARED
    android_glfw.cpp
)

find_library(android-lib android)

if(android-lib)
    target_link_libraries(
        abgmc_android_glfw
        ${android-lib}
    )
endif()
