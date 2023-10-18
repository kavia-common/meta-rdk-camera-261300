
cmake_minimum_required(VERSION 1.6.3)

PROJECT(streamConfigurer)

FILE(GLOB SOURCES
        "src/xStreamerHelper.cpp"
     )

INCLUDE_DIRECTORIES( "include"
                      ${STAGING_DIR_TARGET}/usr/include/rbus )

ADD_EXECUTABLE(${PROJECT_NAME} ${SOURCES})

IF("$ENV{XCAM_MODEL}" STREQUAL "XHB1")
  ADD_DEFINITIONS(-DS5L)
ENDIF()

IF("$ENV{XCAM_MODEL}" STREQUAL "XHC3")
  ADD_DEFINITIONS(-DS2L35M)
ENDIF()

TARGET_LINK_LIBRARIES(${PROJECT_NAME}
                      streamerconsumer
                      pthread
                      rdkloggers
                      miscutils
                      secure_wrapper
                      sysutils
                      breakpad_client
                      breakpadwrap
                      rtMessage
                      msgpackc
                      rbus
                     )

INSTALL(TARGETS ${PROJECT_NAME} RUNTIME DESTINATION bin)
