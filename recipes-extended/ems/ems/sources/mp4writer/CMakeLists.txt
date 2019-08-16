cmake_minimum_required(VERSION 2.6)
PROJECT(mp4writer)

#make the list with all the source files
FILE(GLOB_RECURSE SOURCES "${SOURCES_ROOT}/mp4writer/src/*.cpp" )

#prepare the include directories
INCLUDE_DIRECTORIES( ${CMAKE_SOURCE_DIR}/3rdparty/lua-dev
                        ${CMAKE_SOURCE_DIR}/sources/common/include
                        ${CMAKE_SOURCE_DIR}/sources/thelib/include
                        ${CMAKE_SOURCE_DIR}/sources/mp4writer/include )

ADD_EXECUTABLE(${PROJECT_NAME} ${SOURCES})

TARGET_LINK_LIBRARIES(${PROJECT_NAME}
	thelib
	common
	pthread
	tinyxml
	lua-dev
	ssl
	crypto
	dl
)

INSTALL(TARGETS ${PROJECT_NAME} RUNTIME DESTINATION sbin)

