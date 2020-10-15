cmake_minimum_required(VERSION 1.6.3)
PROJECT(cvr_daemon_kvs)

FILE(GLOB_RECURSE SOURCES "${KVS_CORE_ROOT}/cvr_daemon.cpp" )

include_directories("../../../legacy/upload")

ADD_EXECUTABLE(${PROJECT_NAME} ${SOURCES})

INSTALL(TARGETS ${PROJECT_NAME} RUNTIME DESTINATION bin)
