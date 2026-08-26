cmake_minimum_required(VERSION 3.22)

project(abgmc_native LANGUAGES CXX)

set(CMAKE_CXX_STANDARD 17)
set(CMAKE_CXX_STANDARD_REQUIRED ON)

add_library(abgmc_native SHARED
    abgmc_native.cpp
)

target_include_directories(abgmc_native PRIVATE
    ${CMAKE_CURRENT_SOURCE_DIR}
)

find_library(log-lib log)

target_link_libraries(abgmc_native
    ${log-lib}
)
