
cmake_minimum_required(VERSION 1.6.3)

PROJECT(xstreamer)

FILE(GLOB_RECURSE SOURCES 
        "src/*.cpp"
     )

INCLUDE_DIRECTORIES( "include"
                      ${STAGING_DIR_TARGET}/usr/include )

ADD_DEFINITIONS(-DOPTIMIZED_PARSER)

ADD_EXECUTABLE(${PROJECT_NAME} ${SOURCES})

IF("$ENV{XCAM_MODEL}" STREQUAL "XHB1")
  ADD_DEFINITIONS(-DS5L)
ENDIF()

IF("$ENV{XCAM_MODEL}" STREQUAL "XHC3")
  ADD_DEFINITIONS(-DS2L35M)
ENDIF()

ADD_DEFINITIONS(-DOPTIMIZED_PARSER)

TARGET_LINK_LIBRARIES(${PROJECT_NAME}
                      pthread
                      asound
                      dewarp
                      utils
                      rdkloggers
                      streamerproducer
                      secure_wrapper
                      mongoose
                      miscutils
                      breakpad_client
                      breakpadwrap
                      telemetry_msgsender
                      t2utils
                     )

INSTALL(TARGETS ${PROJECT_NAME} RUNTIME DESTINATION local/bin)
