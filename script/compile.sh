echo "Compiling..."
rm -rf dist && mkdir dist
javac -d ./dist/ -s ./src/ ./src/controller/Controller.java ./src/view/Main.java
echo "Executing..."
java -cp dist view.Main