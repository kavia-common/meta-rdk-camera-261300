cmake_minimum_required(VERSION 1.6.3)
PROJECT(xfinity_polling_config)

FILE(GLOB_RECURSE SOURCES "${CVR_POLLING_ROOT}/*.cpp" )
SET(CVR_ROOT "lib")

find_package(PkgConfig REQUIRED)
pkg_check_modules(PKG_LIBXML2 REQUIRED libxml-2.0)

INCLUDE_DIRECTORIES( "." )
include_directories(${PKG_LIBXML2_INCLUDE_DIRS})

ADD_DEFINITIONS(-DXFINITY_SUPPORT)
ADD_DEFINITIONS(-DRPI_BUILD)

ADD_EXECUTABLE(${PROJECT_NAME} ${SOURCES})

TARGET_LINK_LIBRARIES(${PROJECT_NAME}
                      secure_wrapper
                     )

INSTALL(TARGETS ${PROJECT_NAME} RUNTIME DESTINATION bin)

