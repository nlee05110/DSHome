package tree;
import java.util.Scanner;

public class Driver {

	public static void main(String[] args) {
		BinarySearchTree tree = new BinarySearchTree();
        System.out.println("<<<---------New Tree Instantiated--------->>>");
        insertProgram(tree);
        runProgram(tree);
	}

    public static void insertProgram(BinarySearchTree tree) {
        boolean exitProgram = false;
        Scanner scanner = new Scanner(System.in);
        
        int input=0;

        if(tree.isEmpty()==true){
            System.out.print("Enter value for root node: ");
            input = scanner.nextInt();
            tree.insert(input);
        }

        
        while(exitProgram==false){
            System.out.print("Enter unique value (> or == 0) for child node or [-1 to continue]: ");
            input = scanner.nextInt();

            if(input==-1){
                System.out.println();
                exitProgram = true;

            } else if(tree.search(input)!=null){
                System.out.println("ERR: Duplicate found, enter unique value into insert");

            } else if(input>-1){
                tree.insert(input);

            } else if(input<0){
                System.out.print("ERR: Please insert a unique value that is GREATER THAN or EQUAL to 0, or [-1] to exit: ");
                input = scanner.nextInt();
            }
        }
        
    }

    public static void runProgram(BinarySearchTree tree) {
        Scanner scanner = new Scanner(System.in);
        boolean exitProgram = false;
        int input;
        showTree(tree);
        displayMainMenu();
        System.out.println();
        while(exitProgram==false){
            System.out.print("HOME --- Input options [1-4], show menu [0], or exit [-1]: ");
            input = scanner.nextInt();
            System.out.println();

            switch(input){
                case 0: displayMainMenu(); break;
                case 1: searchProgram(tree); break;
                case 2: displayAllTraversalOrders(tree); break;
                case 3: deleteProgram(tree); break;
                case 4: insertProgram(tree);displayMainMenu(); break;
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
        deleteMenu();
        
        while(exitProgram==false){
            System.out.print("\nDELETE --- Input options [1-2], show menu [0], or go back to main menu [-1]: ");
            input = scanner.nextInt();
            System.out.println();
            switch(input){
                case 0: deleteMenu(); break;
                case 1: deleteVal(tree); break;
                case 2: undoDelete(tree); break;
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
        System.out.println("<<<---------------Delete----------------->>>");
        System.out.println("DELETE NODE----------------------------1:  |"); 
        System.out.println("UNDO PREV (undo previous deletion)-----2:  |"); 
        System.out.println("<<<---------------Delete----------------->>>");
        
    }


    public static void searchNode(BinarySearchTree tree){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the value of node to find:");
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
                case 0: searchMenu(); break;
                case 1: searchNode(tree); break;
                case 2: isEmpty(tree); break;
                case 3: isValidBST(tree); break;
                case 4: getLeaves(tree); break;
                case 5: getMinVal(tree); break;
                case 6: getHeight(tree); break;
                case -1: exitProgram=true; displayMainMenu(); break;
            }

            
        }
    }

    public static void searchMenu(){
        System.out.println("<<<---------------Search----------------->>>");
        System.out.println("SEARCH NODE----------------------------1:  |"); 
        System.out.println("CHECK IF EMPTY-------------------------2:  |"); 
        System.out.println("CHECK IF VALID-------------------------3:  |"); 
        System.out.println("CHECK # LEAVES-------------------------4:  |"); 
        System.out.println("GET MIN VALUE--------------------------5:  |"); 
        System.out.println("GET HEIGHT-----------------------------6:  |"); 
        System.out.println("<<<---------------Search----------------->>>");
        
    }
    public static void displayMainMenu(){
        System.out.println("<<<-------------Main Menu-------------->>>");
        System.out.println("                                         |");
        System.out.println("SEARCH-------------------------------1:  |");
        System.out.println("SHOW---------------------------------2:  |");
        System.out.println("DELETE-------------------------------3:  |");
        System.out.println("INSERT-------------------------------4:  |");
        System.out.println("                                         |");
        System.out.println("<<<---------------Home----------------->>>");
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

    public static void getLeaves(BinarySearchTree tree){
        System.out.printf("# of Leaves: %d\n\n", tree.countLeaves(tree.root));
    }

    public static void isEmpty(BinarySearchTree tree){
       if(tree.isEmpty() == false){
            System.out.print("Tree is NOT empty\n\n"); 
            return;
        }
        System.out.print("Tree is Empty, add a new node or end program\n\n");
    }

    public static void getMinVal(BinarySearchTree tree) {
        System.out.printf("Minimum Value: %d\n\n",tree.findMin(tree.root));
    }

    public static void getHeight(BinarySearchTree tree) {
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
