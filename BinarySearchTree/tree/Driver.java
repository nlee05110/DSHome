package tree;
import java.util.Scanner;

public class Driver {

	public static void main(String[] args) {
		BinarySearchTree tree = new BinarySearchTree();
        System.out.println("<<<---------New Tree Instantiated--------->>>");
        insertProgram(tree);
        mainProgram(tree);
	}

    public static void insertProgram(BinarySearchTree tree) {
        boolean exitProgram = false;
        Scanner scanner = new Scanner(System.in);
        
        int input=0;
        
        while(exitProgram==false){

            //If the root of the BST returns NULL, the tree is empty and a root node is added
            if(tree.isEmpty()==true){
                System.out.print("Enter value for root node (value > 0) or [-1 to continue]: ");
                input = scanner.nextInt();
            } else {
                System.out.print("Enter unique value (> or == 0) for child node or [-1 to continue]: ");
                input = scanner.nextInt();
            }


            //If input is -1, program has ended.
            if(input==-1){
                System.out.println();
                exitProgram = true;

            //Checks if the inputed value is a duplicate value in the BST
            } else if(tree.search(input)!=null){
                System.out.println("ERR: Duplicate found, enter unique value into insert");

            //Inserts a new node into tree if value is greater than zero 
            } else if(input>-1){
                tree.insert(input);

            //Programs will prompt to tell user to add a value >= 0
            } else if(input<0){
                System.out.print("ERR: Please insert a unique value that is GREATER THAN or EQUAL to 0, or [-1] to exit: ");
                input = scanner.nextInt();
            }
        }
        
    }

    public static void mainProgram(BinarySearchTree tree) {
        Scanner scanner = new Scanner(System.in);
        boolean exitProgram = false;
        int input;

        //Displays BST after building the tree for the first time
        showTree(tree);

        //Displays main menu (home) contents.
        displayMainMenu();
        System.out.println();
        while(exitProgram==false){
            System.out.print("HOME --- Input options [1-4], show menu [0], or exit [-1]: ");
            input = scanner.nextInt();
            System.out.println();

            switch(input){

                //Displays main menu (home) contents.
                case 0: displayMainMenu(); break;

                //Runs the SEARCH sub-program.
                case 1: searchProgram(tree); break;

                //Shows BST in all traversal orders.
                case 2: displayAllTraversalOrders(tree); break;

                //Runs the DELETE sub-program.
                case 3: deleteProgram(tree); break;

                //Runs the INSERT program to add new nodes into BST
                case 4: insertProgram(tree);displayMainMenu(); break;
                        
                //Exits the main program, then closes scanner
                case -1: exitProgram=true; scanner.close(); break;
            }
        }
        System.out.println("Goodbye...");
    }

    public static void deleteProgram(BinarySearchTree tree) {
        Scanner scanner = new Scanner(System.in);
        boolean exitProgram = false;
        int input;
        System.out.println();
        
        //Displays the delete sub-program contents.
        deleteMenu();
        
        while(exitProgram==false){
            System.out.print("\nDELETE --- Input options [1-2], show menu [0], or go back to main menu [-1]: ");

            //Takes the input of integer value then runs the switch/case
            input = scanner.nextInt();

            System.out.println();
            switch(input){
                //Displays the delete sub-program contents.
                case 0: deleteMenu(); break;
                
                //Runs the DELETE algorithm.
                case 1: deleteVal(tree); break;

                //Runs the UNDO PREV algorithm to undo a previous deletion. 
                case 2: undoDelete(tree); break;
                
                //Exits the program, then displays the main menu contents.
                case -1: exitProgram=true; displayMainMenu(); break;
            }
        }
    }

    public static void deleteVal(BinarySearchTree tree){
        Scanner scanner = new Scanner(System.in);    
        boolean exitProgram = false;
        System.out.print("DELETE - Enter value to delete, or go back [-1]: ");
        int deletedVal = scanner.nextInt();
        while(exitProgram!=true){
            if(tree.search(deletedVal)==null){
                System.out.print("DELETE - ERR: Please input specified number that is in tree: ");
                deletedVal = scanner.nextInt();
            } else {
                exitProgram = true;
            }
            
        }
        tree.delete(deletedVal);
    }
    
    public static void undoDelete(BinarySearchTree tree) {
        System.out.print("Undoing previous deleted node ---> ");
        if(tree.savedDeletedNode==null){
            System.out.println("ERR: Cannot undo deletion, value stored is NULL");
            return;
        }
        tree.insert(tree.savedDeletedNode.key);
        System.out.println(tree.savedDeletedNode.key);
    }

    public static void deleteMenu(){
        System.out.println("<<<---------------Delete---------------->>>\n"+
                            "DELETE NODE---------------------------1:  |\n"+
                            "UNDO PREV (undo previous deletion)----2:  |\n"+
                            "<<<--------------Delete----------------->>>");
        
    }


    public static void searchNode(BinarySearchTree tree){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the value of node to find: ");
        int searchVal = scanner.nextInt();
        System.out.println();
        Node searchNode = tree.search(searchVal);
        displayNodeContents(tree, searchNode);
        System.out.println();
    }

    public static void searchProgram(BinarySearchTree tree){
        Scanner scanner = new Scanner(System.in);
        boolean exitProgram = false;
        int input;
        System.out.println();
        searchMenu();
        System.out.println();
        
        while(exitProgram==false){
            System.out.print("SEARCH - Enter options [1-4], show menu [0], or go back [-1]: ");
            input = scanner.nextInt();
            System.out.println();
            switch(input){
                //Runs searchMenu() method contents to display visual options in the SEARCH sub-program.
                case 0: searchMenu(); break; 

                //Runs the SEARCH algorithm to find the specified node.
                case 1: searchNode(tree); break; 

                //Runs isEmpty algorithm to check if tree is EMPTY.
                case 2: isEmpty(tree); break; 

                //Validates the tree if confirm BST IS a valid BST.
                case 3: isValidBST(tree); break; 
                
                //Runs the getLeaves algorithm to return a # of leaves in the tree.
                case 4: getLeaves(tree); break; 

                //Returns the minimum value in tree.
                case 5: getMinVal(tree); break; 

                //Runs the getHeight algorithm to calculate the height of the tree.
                case 6: getHeight(tree); break; 

                //Exits sub-program, then displays main menu contents.
                case -1: exitProgram=true; displayMainMenu(); break; 
            }

            
        }
    }

    public static void searchMenu(){
        
        System.out.println("<<<---------------Search---------------->>>\n"+
                            "SEARCH NODE---------------------------1:  |\n"+
                            "CHECK IF EMPTY------------------------2:  |\n"+
                            "CHECK IF VALID------------------------3:  |\n"+
                            "CHECK # LEAVES------------------------4:  |\n"+
                            "GET MIN VALUE-------------------------5:  |\n"+
                            "GET HEIGHT----------------------------6:  |\n"+
                            "<<<--------------Search----------------->>>");
    }
    public static void displayMainMenu(){

        System.out.println("<<<--------------Main Menu-------------->>>\n"+
                            "SEARCH--------------------------------1:  |\n"+
                            "SHOW----------------------------------2:  |\n"+
                            "DELETE--------------------------------3:  |\n"+
                            "INSERT--------------------------------4:  |\n"+
                            "<<<----------------Home----------------->>>");
    }

    public static void displayNodeContents(BinarySearchTree tree, Node root){
        if(root!=null) {
            if(tree.hasRightChild(root)&&tree.hasLeftChild(root)){
			    System.out.printf("NODE: %s VAL: %d LEFT: %d RIGHT: %d\n",root, root.key, root.left.key, root.right.key);
            }else if(tree.hasRightChild(root)){
			    System.out.printf("NODE: %s VAL: %d LEFT: NULL RIGHT: %d\n", root, root.key, root.right.key);
            }else if(tree.hasLeftChild(root)){
			    System.out.printf("NODE: %s VAL: %d LEFT: %d RIGHT: NULL\n", root, root.key, root.left.key);
            } else {
			    System.out.printf("NODE: %s VAL: %d LEFT: NULL RIGHT: NULL\n", root, root.key);
            }
        } else {
            System.out.println("ERR: Node does not exist");
        }
			
    }

    public static void getLeaves(BinarySearchTree tree){ //Returns # of leaves in the tree
        System.out.printf("# of Leaves: %d\n\n", tree.getLeaves());
    }

    public static void isEmpty(BinarySearchTree tree){ //Checks if tree is empty 
       if(tree.isEmpty() == false){
            System.out.print("Tree is NOT empty\n\n"); 
            return;
        }
        System.out.print("Tree is Empty, add a new node or end program\n\n");
    }

    public static void getMinVal(BinarySearchTree tree) { //Returns the minimum value in tree
        int min = tree.findMin(tree.root);
        if(min == -1) {
            System.out.println("ERR: Unexpected value in tree, or tree is empty?\n");  
        } else {
            System.out.printf("Minimum Value: %d\n\n", min);
        }
    }

    public static void getHeight(BinarySearchTree tree) { //Returns the height in tree
        if(tree.isEmpty()==false) tree.compareVal=1;
        System.out.printf("BST Height: %d\n\n",tree.getHeight());
        
    }
    public static void displayAllTraversalOrders(BinarySearchTree tree) {
        inOrderTraversal(tree);
        preOrderTraversal(tree);
        postOrderTraversal(tree);
    }

    public static void isValidBST(BinarySearchTree tree){
        tree.isValidBST(tree.root);
        if(tree.isValid==true){
            System.out.print("Binary Search Tree is VALID\n\n"); 
            return;
        }
        System.out.print("Binary Search Tree is NOT VALID\n\n");
    }

    public static void showTree(BinarySearchTree tree){
        System.out.println();
        System.out.println("<<<-----------BINARY SEARCH TREE------------>>>");
        tree.postOrderTraversal(tree.root);
        System.out.println();
    }

    public static void inOrderTraversal(BinarySearchTree tree){
        System.out.println("----------In Order Traversal (LEFT-->ROOT-->RIGHT)------------");
		tree.inOrderTraversal(tree.root);
		System.out.println();
    }

    public static void preOrderTraversal(BinarySearchTree tree){
        System.out.println("----------Pre Order Traversal (ROOT-->LEFT-->RIGHT)-----------");
		tree.preOrderTraversal(tree.root);
		System.out.println();
    }
    
    public static void postOrderTraversal(BinarySearchTree tree){
        System.out.println("----------Post Order Traversal (LEFT-->RIGHT-->ROOT)----------");
		tree.postOrderTraversal(tree.root);
		System.out.println();
    }
}
