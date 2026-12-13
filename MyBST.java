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
    public ArrayList<PeopleRecord> search(String name, String surname){
        ArrayList<PeopleRecord> found = new ArrayList<>();

        searchRec(firstWord, name, surname, found);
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
    //counting total of nodes
private int countNodes(PeopleRecord currNode){
    if(currNode == null){
        return 0;
    }

    return 1 + countNodes(currNode.left) + countNodes(currNode.right);
}

//finding the height of the tree
private int height(PeopleRecord currNode){
    if(currNode == null){
        return -1;
    }

    int leftHeight = height(currNode.left);
    int rightHeight = height(currNode.right);

    return 1 + Math.max(leftHeight, rightHeight);
}

//total nodes and height of the tree
public int[] getInfo(){
    int totalNodes = countNodes(firstWord);
    int treeHeight = height(firstWord);

    return new int[]{totalNodes, treeHeight};
}
// getting all records from the tree
public ArrayList<PeopleRecord> getAllRecords(){
    ArrayList<PeopleRecord> records = new ArrayList<>();

    inOrder(firstWord, records);

    return records;
}

//inOrder traversal method
private void inOrder(PeopleRecord currNode, ArrayList<PeopleRecord> records){
    if(currNode == null){
        return;
    }

    inOrder(currNode.left, records);
    records.add(currNode);
    inOrder(currNode.right, records);
}
    //BONUS: used overloading to print the tree sideways
    //used small version without depth argument to call it easier
    //WARNING: this method will print the tree from left to right, 
    // so you need to turn your head left to see it properly
    public void printTree(int mDep){
        printTree(firstWord, 0, mDep);
    }

    //if we want to see layers starting not only from 0
    //used recursion to go through layer by layer, for 
    // each reqursion prints one node, it goes by inorder traversal 
    private void printTree(PeopleRecord node, int dep, int mDep){
        if(node == null || dep > mDep){
            return;
        }
        printTree(node.right, dep + 1, mDep);
        System.out.println("      ".repeat(dep) + "[" + node.getName() + " " + node.getSurname() + "]");
        printTree(node.left, dep + 1, mDep);
    }
}

