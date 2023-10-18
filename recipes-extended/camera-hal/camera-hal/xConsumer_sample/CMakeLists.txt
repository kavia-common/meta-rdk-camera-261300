cmake_minimum_required(VERSION 1.6.3)

PROJECT(xstream_test)

FILE(GLOB SOURCES
        "xstream_test_app.cpp"
    )

ADD_DEFINITIONS(-DOPTIMIZED_PARSER)

ADD_EXECUTABLE(${PROJECT_NAME} ${SOURCES})

ADD_LIBRARY(${PROJECT_NAME} ${LIB_TYPE} ${SOURCES} )

TARGET_LINK_LIBRARIES(${PROJECT_NAME}
                      rdkloggers
                      streamerconsumer
                     )

INSTALL(TARGETS ${PROJECT_NAME} RUNTIME DESTINATION local/bin)