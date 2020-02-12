cmake_minimum_required(VERSION 2.6)
find_package(Threads)
PROJECT(rdkcmediaserver)

#prepare the include directories
INCLUDE_DIRECTORIES( 
                        ${CMAKE_SOURCE_DIR}/sources/common/include
                        ${CMAKE_SOURCE_DIR}/sources/thelib/include )

IF(${LIB_TYPE} MATCHES "STATIC")
	GET_PROPERTY(APPS_DEFINES GLOBAL PROPERTY ACTIVE_APPS)
	GET_PROPERTY(APPS_LIBS GLOBAL PROPERTY ACTIVE_APPS_LIBS)
	ADD_DEFINITIONS(${APPS_DEFINES})
ELSE(${LIB_TYPE} MATCHES "STATIC")
	SET(APPS_LIBS "")
ENDIF(${LIB_TYPE} MATCHES "STATIC")


ADD_EXECUTABLE(${PROJECT_NAME} ${SOURCES_ROOT}/rdkcmediaserver/src/rdkcmediaserver.cpp)

TARGET_LINK_LIBRARIES(${PROJECT_NAME}
	${APPS_LIBS}
	thelib
	common
	tinyxml
	lua-dev
	ssl
	crypto
	dl
	usrsctplib
	rdkcrouter
)

INSTALL(TARGETS ${PROJECT_NAME} RUNTIME DESTINATION bin/rms/bin)

