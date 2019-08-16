cmake_minimum_required(VERSION 2.6.3)
PROJECT(tests)

#make the list with all the source files
FILE(GLOB_RECURSE SOURCES "${SOURCES_ROOT}/tests/src/*.cpp" )

INCLUDE_DIRECTORIES(    ${CMAKE_SOURCE_DIR}/sources/common/include
                        ${CMAKE_SOURCE_DIR}/sources/thelib/include
                        ${CMAKE_SOURCE_DIR}/sources/tests/include )

ADD_EXECUTABLE(${PROJECT_NAME}  ${SOURCES})

TARGET_LINK_LIBRARIES(${PROJECT_NAME}
	common
	thelib
	ssl
	crypto
	tinyxml
	lua-dev
	dl	
	)

INSTALL(TARGETS ${PROJECT_NAME} RUNTIME DESTINATION sbin)
