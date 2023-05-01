javac -d build ./src/puzzlePack/model/*.java ./src/puzzlePack/vue/vueGraphique/*.java ./src/puzzlePack/controller/*.java ./src/puzzlePack/vue/vueConsole/*.java ./src/puzzlePack/demoPackage/*.java 

clear

#java -cp build vue.vueGraphique.GraphiqueVue

java -cp build demoPackage.Demo
