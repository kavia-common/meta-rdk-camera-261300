cmake_minimum_required(VERSION 1.6.3)
PROJECT(smartthumbnail_cvr_lite)

FILE(GLOB_RECURSE SOURCES "${THUMBNAIL_CVR_LITE_ROOT}/*.cpp" )

INCLUDE_DIRECTORIES( "${THUMBNAIL_CVR_LITE_ROOT}/include" )

ADD_DEFINITIONS(-DRPI_BUILD)
ADD_DEFINITIONS(-DUSE_FILE_UPLOAD)

ADD_EXECUTABLE(${PROJECT_NAME} ${SOURCES})

TARGET_LINK_LIBRARIES(${PROJECT_NAME}
                      rtMessage
                      httpclient
                      RFCConfig
                      rdkloggers
                      configmgr
                      pthread
                      opencv_core
                      opencv_imgcodecs
                     )

INSTALL(TARGETS ${PROJECT_NAME} RUNTIME DESTINATION bin)

