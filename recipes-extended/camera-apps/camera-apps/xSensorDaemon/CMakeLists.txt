
cmake_minimum_required(VERSION 1.6.3)

PROJECT(sensor_daemon)

FILE(GLOB SOURCES
        "src/xSensor.cpp"
     )

INCLUDE_DIRECTORIES( "include" 
                      ${INCLUDE_DIR_PEHAL}
                      ${STAGING_DIR_TARGET}/usr/include/
                      ${STAGING_DIR_TARGET}/usr/include/rbus )

ADD_EXECUTABLE(${PROJECT_NAME} ${SOURCES})

IF("$ENV{XCAM_MODEL}" STREQUAL "XHB1")
  ADD_DEFINITIONS(-DS5L)
ENDIF()

IF("$ENV{XCAM_MODEL}" STREQUAL "XHC3")
  ADD_DEFINITIONS(-DS2L35M)
ENDIF()

ADD_DEFINITIONS(-DHAS_IRCUTTER)

TARGET_LINK_LIBRARIES(${PROJECT_NAME}
                      rdkloggers
                      miscutils
                      pehal
                      cgicomm
                      imgprochal
                      sccomm
                      amp
                      amdev
                      dewarp
                      utils
                      asound
                      mxml
                      crypto
                      ssl
                      rtMessage
                      breakpad_client
                      breakpadwrap
                      msgpackc
                      rbus
                      pthread
                      telemetry_msgsender
                      t2utils
                     )
IF("$ENV{XCAM_MODEL}" STREQUAL "XHB1")
  TARGET_LINK_LIBRARIES(${PROJECT_NAME} img_dsp_s5l_dyn img_algo_s5l_dyn)
ENDIF()

IF("$ENV{XCAM_MODEL}" STREQUAL "XHC3")
  TARGET_LINK_LIBRARIES(${PROJECT_NAME} img_algo_s2l)
ENDIF()

INSTALL(TARGETS ${PROJECT_NAME} RUNTIME DESTINATION local/bin)
