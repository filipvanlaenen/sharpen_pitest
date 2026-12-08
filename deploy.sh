#!/bin/bash
#
# Deploys sharpen_pitest to ~/bin

cp pitest ~/bin
chmod a+x ~/bin/pitest

cp pitest.java ~/bin
cp jpitest ~/bin
chmod a+x ~/bin/jpitest

cp sharpen_pitest.rb ~/bin
chmod a+x ~/bin/sharpen_pitest.rb

GIT_DIR=$HOME/git/sharpen_pitest
OPT_DIR=/opt/sharpen_pitest

cd $GIT_DIR
mvn clean compile assembly:single

sudo cp $GIT_DIR/sharpen_pitest.sh $OPT_DIR
sudo cp $GIT_DIR/target/sharpenpitest-1.0-SNAPSHOT-jar-with-dependencies.jar $OPT_DIR