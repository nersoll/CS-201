class MyBST {
    
    //BST root word 
    private PeopleRecord firstWord;

    //constructor class will starts here
    MyBST(){
        firstWord = null;
    }


    //insert method will starts here
    public void insert(PeopleRecord record){
        
        if(firstWord == null){
            firstWord = record;
        } else {
            insertRec(firstWord, record);
        }


    }
    private void insertRec(PeopleRecord currNode, PeopleRecord key){
        int answer = key.compareTo(currNode);
        if(answer < 0){
            //check if the left node is null
            //move to the left 
            if(currNode.left == null){
                currNode.left = key; //if null insert the record 
            } else { 
                insertRec(currNode.left, key); //if not then call insertRec one more time 
            }

            
            //if not then call insertRec one more time 
        } else {
            //check if the right node is null
            //move to the right 
            if(currNode.right == null){
                currNode.right = key; //if null insert the record 
            } else { 
                insertRec(currNode.right, key); //if not then call insertRec one more time 
            }

        }
    }
}  