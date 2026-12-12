import java.util.ArrayList;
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
    public ArrayList<PeopleRecord> search(String name, Strung surname){
        ArrayList<PeopleRecord> found = new ArrayList<>();

        searchRec(firstWord, name, surnmame, found);
        return found;
    }
    private void searchRec(PeopleRecord currNode, String name, String surname, ArrayList<PeopleRecord> found){
        
        if(currNode == null){//to stop the program from crashing if the name is not found
            return;
        }
        int answer = name.compareTo(currNode.getName()); //comparing current name and the name we are searching for
        if(answer == 0){
            answer = surname.compareTo(currNode.getSurname());
        }
        //if the name is less than the current name then move to the left node
        //if the name is greater than the current name then move to the right node
        if(answer < 0){
            searchRec(currNode.left, name, surname,found);
        }else if(answer > 0){
            searchRec(currNode.right, name, surname, found);
        } else {
            found.add(currNode);//if the name and surname are equal then add the record to the found arraylist
            searchRec(currNode.right, name, surname, found);
        }
    }
}  