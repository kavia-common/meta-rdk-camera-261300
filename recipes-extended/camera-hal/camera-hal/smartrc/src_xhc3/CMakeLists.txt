cmake_minimum_required(VERSION 1.6.3)

PROJECT(smartrc)

FILE(GLOB SOURCES
        "smartrc.cpp"
     )

string (REPLACE "-mfpu=vfp" "-mfpu=neon" CMAKE_CXX_FLAGS ${CMAKE_CXX_FLAGS})  
string (REPLACE "-mfpu=vfp" "-mfpu=neon" CMAKE_C_FLAGS ${CMAKE_C_FLAGS})

link_directories(${STAGING_DIR_TARGET}/sdk/fsroot/src/amba/prebuild/ambarella/library/smartrc/lib/arch_s2l
        ${STAGING_DIR_TARGET}/sdk/fsroot/src/amba/prebuild/data_transfer )

INCLUDE_DIRECTORIES( ${STAGING_DIR_TARGET}/sdk/fsroot/src/amba/prebuild/ambarella/library/smartrc/include
        ${STAGING_DIR_TARGET}/sdk/fsroot/src/amba/packages/data_transfer )

ADD_EXECUTABLE(${PROJECT_NAME} ${SOURCES})

TARGET_LINK_LIBRARIES(${PROJECT_NAME}
        -lsmartrc
        -lpthread
        -lrdkloggers
        -lmiscutils
        -ldatatx
        -lbreakpad_client
        -lbreakpadwrap
        )

INSTALL(TARGETS ${PROJECT_NAME}  RUNTIME DESTINATION bin)
