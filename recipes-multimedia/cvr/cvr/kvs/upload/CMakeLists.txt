cmake_minimum_required(VERSION 1.6.3)
PROJECT(cvrupload_kvs)

SET(CVR_ROOT "lib")

SET(LIB_TYPE SHARED)

find_package(PkgConfig REQUIRED)
pkg_check_modules(PKG_gstreamer1 REQUIRED gstreamer-1.0)

FILE(GLOB SOURCES 
        "*.cpp"
     )

INCLUDE_DIRECTORIES(".")
include_directories(${PKG_gstreamer1_INCLUDE_DIRS})

ADD_LIBRARY(${PROJECT_NAME} ${LIB_TYPE} ${SOURCES} )

IF(${LIB_TYPE} MATCHES "SHARED")
    INSTALL(TARGETS ${PROJECT_NAME} LIBRARY DESTINATION ${CVR_ROOT})
ENDIF(${LIB_TYPE} MATCHES "SHARED")

