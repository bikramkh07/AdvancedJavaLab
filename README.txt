# Advanced Java Lab - Bikram Khadka
# TU BCA 6th Semester

==================================================
  FOLDER STRUCTURE
==================================================
  GUI/        → Programs 1-25  (Swing GUI)
  Beans/      → Programs 26-29 (JavaBeans)
  servlets/   → Programs 30-33 (Servlets - needs Tomcat)

==================================================
  HOW TO RUN (GUI & Beans) — Programs 1-29
==================================================

Windows:
  cd gui
  javac StartupWindow.java
  java StartupWindow

  Or use the compile_gui.bat script inside the folder.

Linux/Mac:
  cd gui
  javac StartupWindow.java && java StartupWindow

  Or: bash compile_gui.sh

  For JavaBeans (run StudentBean.java first, others depend on it):
  cd beans
  javac StudentBean.java && java StudentBean
  javac BeanIntro.java  && java BeanIntro
  javac BoundProp.java  && java BoundProp
  javac Persist.java    && java Persist

==================================================
  HOW TO RUN SERVLETS (Programs 30-33)
--------------------------------------------------
  Servlets require Apache Tomcat. Steps:
  1. Download Apache Tomcat from https://tomcat.apache.org
  2. Copy servlet .java files to Tomcat's webapps/ROOT/WEB-INF/classes/
  3. Add servlet-api.jar to your classpath:
       Windows: set CLASSPATH=%TOMCAT_HOME%\lib\servlet-api.jar
       Linux:   export CLASSPATH=$TOMCAT_HOME/lib/servlet-api.jar
  4. Compile: javac -cp $CLASSPATH YourServlet.java
  5. Start Tomcat and visit: http://localhost:8080/YourServlet

==================================================
  NOTE ON IMAGE PROGRAMS (16, 17, 18)
--------------------------------------------------
  ThemeWallpaper.java → needs img1.jpg and img2.jpg
  PhotoViewer.java    → needs a.jpg and b.jpg
  ImageEditor.java    → needs image.jpg
  Place the images in the same folder as the .java file.

==================================================
  Programs 26–29 (JavaBeans)
--------------------------------------------------
  Compile StudentBean.java first, others depend on it
==================================================
Author: Bikram Khadka
