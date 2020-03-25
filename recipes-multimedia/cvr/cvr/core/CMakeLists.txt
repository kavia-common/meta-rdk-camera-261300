cmake_minimum_required(VERSION 1.6.3)
PROJECT(cvr_daemon)

FILE(GLOB_RECURSE SOURCES "${CVR_CORE_ROOT}/cvr_daemon.cpp" )

SET(CVR_ROOT "lib")

find_package(PkgConfig REQUIRED)
pkg_check_modules(PKG_gstreamer1 REQUIRED gstreamer-1.0)

include_directories(${PKG_gstreamer1_INCLUDE_DIRS})
include_directories("../legacy/upload")

ADD_DEFINITIONS(-DXFINITY_SUPPORT)
ADD_DEFINITIONS(-D_SUPPORT_OBJECT_DETECTION_IV_)
ADD_DEFINITIONS(-DRPI_BUILD)

ADD_EXECUTABLE(${PROJECT_NAME} ${SOURCES})

INSTALL(TARGETS ${PROJECT_NAME} RUNTIME DESTINATION bin)
