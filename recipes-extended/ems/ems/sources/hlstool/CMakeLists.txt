cmake_minimum_required(VERSION 2.6.3)
find_package(Threads)
PROJECT(hlstool)

#make the list with all the source files
FILE(GLOB_RECURSE SOURCES "${SOURCES_ROOT}/hlstool/src/*.cpp" )

#prepare the include directories
INCLUDE_DIRECTORIES( 
                        ${CMAKE_SOURCE_DIR}/sources/common/include
                        ${CMAKE_SOURCE_DIR}/sources/thelib/include
                        ${CMAKE_SOURCE_DIR}/sources/hlstool/include
                        ${CMAKE_SOURCE_DIR}/sources/applications/rdkcrouter/include )

ADD_EXECUTABLE(${PROJECT_NAME} ${SOURCES})

TARGET_LINK_LIBRARIES(${PROJECT_NAME}
	rdkcrouter
	thelib
	common
	tinyxml
	lua-dev
	ssl
	crypto
	dl
	usrsctplib
)

INSTALL(TARGETS ${PROJECT_NAME} RUNTIME DESTINATION bin)

