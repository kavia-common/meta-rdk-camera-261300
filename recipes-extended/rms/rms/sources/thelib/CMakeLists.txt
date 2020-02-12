cmake_minimum_required(VERSION 2.6)
PROJECT(thelib)

#make the list with all the source files
FILE(GLOB_RECURSE SOURCES "${SOURCES_ROOT}/thelib/src/*.cpp" )

IF(SOCKREACTOR MATCHES "NET_KQUEUE")
	#MESSAGE(STATUS "socket reactor: kqueue")
	SET(KEEP ".*/netio/kqueue/.*")
ELSEIF(SOCKREACTOR MATCHES "NET_EPOLL")
	#MESSAGE(STATUS "socket reactor: epoll")
	SET(KEEP ".*/netio/epoll/.*")
ELSEIF(SOCKREACTOR MATCHES "NET_SELECT")
	#MESSAGE(STATUS "socket reactor: select")
	SET(KEEP ".*/netio/select/.*")
ENDIF(SOCKREACTOR MATCHES "NET_KQUEUE")

FOREACH(CURRENT ${SOURCES})
	IF(${CURRENT} MATCHES ".*/netio/(epoll|select|kqueue|iocp)/.*")
		#MESSAGE(STATUS "Evaluate ${CURRENT}")
		IF(${CURRENT} MATCHES "${KEEP}")
			#MESSAGE(STATUS "KEEP ${CURRENT}")
		ELSE(${CURRENT} MATCHES "${KEEP}")
			#MESSAGE(STATUS "REMOVE ${CURRENT}")
			LIST(APPEND TOBEREMOVED "${CURRENT}")
		ENDIF(${CURRENT} MATCHES "${KEEP}")
	ENDIF(${CURRENT} MATCHES ".*/netio/(epoll|select|kqueue|iocp)/.*")
ENDFOREACH(CURRENT)

FOREACH(CURRENT ${TOBEREMOVED})
	#MESSAGE(STATUS "*** REMOVE ${CURRENT}")
	LIST(REMOVE_ITEM SOURCES "${CURRENT}")
ENDFOREACH(CURRENT ${TOBEREMOVED})

LIST(SORT SOURCES)
FOREACH(CURRENT ${SOURCES})
	#MESSAGE(STATUS "+++ ${CURRENT}")
ENDFOREACH(CURRENT ${SOURCES})


#prepare the include directories
INCLUDE_DIRECTORIES( ${CMAKE_SOURCE_DIR}/sources/common/include
                     ${CMAKE_SOURCE_DIR}/sources/thelib/include )

find_package(PkgConfig REQUIRED)
pkg_check_modules(PKG_gstreamer REQUIRED gstreamer-1.0)
pkg_check_modules(PKG_gstapp REQUIRED gstreamer-app-1.0)

#create the library
ADD_LIBRARY(${PROJECT_NAME} ${LIB_TYPE} ${SOURCES})

target_include_directories(${PROJECT_NAME} PUBLIC ${PKG_gstreamer_INCLUDE_DIRS} )

IF(${LIB_TYPE} MATCHES "SHARED")
	TARGET_LINK_LIBRARIES(${PROJECT_NAME}
		common
		dl
		crypto
		ssl
		usrsctplib
		pthread
		sysUtils
		${PKG_gstreamer_LIBRARIES}
		${PKG_gstapp_LIBRARIES}
		RFCConfig
		)

	INSTALL(TARGETS ${PROJECT_NAME} LIBRARY DESTINATION ${RDKCMEDIASERVER_ROOT})
ENDIF(${LIB_TYPE} MATCHES "SHARED")

