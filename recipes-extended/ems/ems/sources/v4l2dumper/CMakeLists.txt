cmake_minimum_required(VERSION 2.6)
PROJECT(v4l2dumper)

#make the list with all the source files
FILE(GLOB_RECURSE SOURCES "${SOURCES_ROOT}/v4l2dumper/src/*.cpp" )

#prepare the include directories
INCLUDE_DIRECTORIES( ${CMAKE_SOURCE_DIR}/sources/common/include
                        ${CMAKE_SOURCE_DIR}/sources/v4l2dumper/include )

ADD_EXECUTABLE(${PROJECT_NAME} ${SOURCES})

TARGET_LINK_LIBRARIES(${PROJECT_NAME}
        common
	tinyxml
	lua-dev
	ssl
	crypto
	dl
	pthread
)

INSTALL(TARGETS ${PROJECT_NAME} RUNTIME DESTINATION sbin)

