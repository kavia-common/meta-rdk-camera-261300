cmake_minimum_required(VERSION 1.6.3)

PROJECT(smartrc_v1)

FILE(GLOB SOURCES
        "smartrc.cpp"
     )

link_directories(${STAGING_DIR_TARGET}/sdk/fsroot/src/amba/prebuild/ambarella/library/smartrc/lib/arch_s5l
        ${STAGING_DIR_TARGET}/sdk/fsroot/src/amba/prebuild/data_transfer )

INCLUDE_DIRECTORIES( ${STAGING_DIR_TARGET}/sdk/fsroot/src/amba/prebuild/ambarella/library/smartrc/include
        ${STAGING_DIR_TARGET}/sdk/fsroot/src/amba/packages/data_transfer )

ADD_EXECUTABLE(${PROJECT_NAME} ${SOURCES})

TARGET_LINK_LIBRARIES(${PROJECT_NAME}
        smartrc
        pthread
        rdkloggers
        miscutils
        datatx
        breakpad_client
        breakpadwrap
        )

INSTALL(TARGETS ${PROJECT_NAME} RUNTIME DESTINATION bin)