#!/bin/bash
echo "Compiling JavaBeans..."
javac StudentBean.java && echo "StudentBean OK"
javac BeanIntro.java   && echo "BeanIntro OK"
javac BoundProp.java   && echo "BoundProp OK"
javac Persist.java     && echo "Persist OK"
echo "Done!"
