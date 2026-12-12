class MyBST {
    
    //BST root word 
    private PeopleRecord firstWord;

    //constructor class will starts here
    MyBST(){
        firstWord = null;
    }

}
//insert method will starts here
public void insert(PeopleRecord record){
    
    if(firstWord == null){
        firstWord = record;
    } else {
        insertRec(firstWord, record);
    }

}
