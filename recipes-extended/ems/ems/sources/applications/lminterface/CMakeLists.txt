cmake_minimum_required(VERSION 2.6)
PROJECT(lminterface)

#make the list with all the source files
FILE(GLOB_RECURSE SOURCES "${SOURCES_ROOT}/applications/lminterface/src/*.cpp" )

SET(CMAKE_INSTALL_NAME_DIR "${CMAKE_INSTALL_PREFIX}/${CRTMPSERVER_ROOT}/${PROJECT_NAME}")

#prepare the include directories
INCLUDE_DIRECTORIES(  ${CMAKE_SOURCE_DIR}/sources/common/include
                      ${CMAKE_SOURCE_DIR}/sources/thelib/include
                      ${CMAKE_SOURCE_DIR}/sources/applications/lminterface/include )

string(TOUPPER ${PROJECT_NAME} TEMP_APP_NAME)

#create the library
ADD_LIBRARY(${PROJECT_NAME} ${LIB_TYPE} ${SOURCES})

IF(${LIB_TYPE} MATCHES "SHARED")
    TARGET_LINK_LIBRARIES(${PROJECT_NAME} thelib)
    INSTALL(TARGETS ${PROJECT_NAME} LIBRARY DESTINATION ${CRTMPSERVER_ROOT}/${PROJECT_NAME})
ENDIF(${LIB_TYPE} MATCHES "SHARED")

