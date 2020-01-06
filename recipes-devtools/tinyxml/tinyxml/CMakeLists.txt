cmake_minimum_required(VERSION 1.6.3)

PROJECT(tinyxml)

#variable setting
SET(LIB_TYPE SHARED)
SET(TINYXML_ROOT "lib")

#make the list with all the source files
FILE(GLOB_RECURSE SOURCES "*.cpp")

#prepare the include directories
INCLUDE_DIRECTORIES( "." )

#create the library
ADD_LIBRARY(${PROJECT_NAME} ${LIB_TYPE} ${SOURCES} )

#Install lib and .h file
install(DIRECTORY "." DESTINATION "${CMAKE_INSTALL_INCLUDEDIR}"
	FILES_MATCHING PATTERN "*.h" PATTERN ".git" EXCLUDE PATTERN "oe-logs" EXCLUDE PATTERN "oe-workdir" EXCLUDE)

IF(${LIB_TYPE} MATCHES "SHARED")
    INSTALL(TARGETS ${PROJECT_NAME} LIBRARY DESTINATION ${TINYXML_ROOT})
ENDIF(${LIB_TYPE} MATCHES "SHARED")
