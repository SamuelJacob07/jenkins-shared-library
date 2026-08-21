def call() {
    echo "Creating workspace structure..."

    sh '''
        mkdir -p learning-project
        mkdir -p learning-project/source
        mkdir -p learning-project/build
        mkdir -p learning-project/test

        echo "Hello from Jenkins Shared Library" > learning-project/source/app.txt

        cp learning-project/source/app.txt learning-project/build/

        echo "Workspace structure created successfully."
    '''
}
