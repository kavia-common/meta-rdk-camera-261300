cmake_minimum_required(VERSION 2.6)
PROJECT(common)

#make the list with all the source files
FILE(GLOB_RECURSE SOURCES "${SOURCES_ROOT}/common/src/*.cpp" )

#prepare the include directories
INCLUDE_DIRECTORIES(
			${CMAKE_SOURCE_DIR}/sources/common/include
		   )

#create the library
ADD_LIBRARY(${PROJECT_NAME} ${LIB_TYPE} ${SOURCES})


IF(${LIB_TYPE} MATCHES "SHARED")

	TARGET_LINK_LIBRARIES(
		${PROJECT_NAME}
		lua-dev
		tinyxml
		ssl
		crypto
		pthread
		rdkloggers
		)

	INSTALL(TARGETS ${PROJECT_NAME} LIBRARY DESTINATION ${RDKCMEDIASERVER_ROOT})

ENDIF(${LIB_TYPE} MATCHES "SHARED")

