cmake_minimum_required(VERSION 1.6.3)
PROJECT(thumbnail_upload)

FILE(GLOB_RECURSE SOURCES "${THUMBNAIL_SRC_ROOT}/*.cpp" )

INCLUDE_DIRECTORIES( "." )

ADD_DEFINITIONS(-DRPI_BUILD)

ADD_EXECUTABLE(${PROJECT_NAME} ${SOURCES})

TARGET_LINK_LIBRARIES(${PROJECT_NAME}
                      rtMessage
                      httpclient
                      RFCConfig
                      rdkloggers
                      configmgr
                      pthread
                     )

INSTALL(TARGETS ${PROJECT_NAME} RUNTIME DESTINATION bin)

