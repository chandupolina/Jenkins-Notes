pipeline {
    agent any 
    parameters {
        string (name: 'PERSON', defaultValue: 'Mr Jenkins', description: 'who should i say hello to?')
        string (name: 'BRANCH_NAME', default_value: "main", description: "whats the branch i should build??")
        booleanParam( 
            name :'TOGGLE'
            defaultValue:true,
            description:'toggle-this-value'
        )
        choice (
            
        )
    }
}