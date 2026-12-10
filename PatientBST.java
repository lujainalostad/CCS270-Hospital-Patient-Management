/**
 * Binary Search Tree for storing and managing Patient records.
 * Patient ID is used as the key.
 */
public class PatientBST {

    private BSTNode root;

    public PatientBST() {
        root = null;
    }

    /**
     * Inserts a patient into the BST.
     * @return true if inserted; false for null or duplicate patient IDs.
     */
    public boolean insert(Patient patient) {
        if (patient == null) {
            return false;
        }

        if (root == null) {
            root = new BSTNode(patient);
            return true;
        }

        BSTNode current = root;

        while (true) {
            int newID = patient.getPatientID();
            int currentID = current.getPatient().getPatientID();

            if (newID == currentID) {
                return false; // Duplicate ID
            } else if (newID < currentID) {
                if (current.getLeft() == null) {
                    current.setLeft(new BSTNode(patient));
                    return true;
                }
                current = current.getLeft();
            } else {
                if (current.getRight() == null) {
                    current.setRight(new BSTNode(patient));
                    return true;
                }
                current = current.getRight();
            }
        }
    }

    /**
     * Searches for a patient by ID.
     * @return the Patient if found; otherwise null.
     */
    public Patient search(int patientID) {
        BSTNode current = root;

        while (current != null) {
            int currentID = current.getPatient().getPatientID();

            if (patientID == currentID) {
                return current.getPatient();
            } else if (patientID < currentID) {
                current = current.getLeft();
            } else {
                current = current.getRight();
            }
        }

        return null;
    }

    /**
     * Deletes a patient by ID.
     * Handles leaf nodes, nodes with one child, and nodes with two children.
     * @return true if a patient was deleted; false if the ID does not exist.
     */
    public boolean delete(int patientID) {
        if (search(patientID) == null) {
            return false;
        }

        root = deleteNode(root, patientID);
        return true;
    }

    private BSTNode deleteNode(BSTNode node, int patientID) {
        if (node == null) {
            return null;
        }

        int nodeID = node.getPatient().getPatientID();

        if (patientID < nodeID) {
            node.setLeft(deleteNode(node.getLeft(), patientID));
        } else if (patientID > nodeID) {
            node.setRight(deleteNode(node.getRight(), patientID));
        } else {
            // Case 1: No children (leaf node)
            if (node.getLeft() == null && node.getRight() == null) {
                return null;
            }

            // Case 2a: Only right child
            if (node.getLeft() == null) {
                return node.getRight();
            }

            // Case 2b: Only left child
            if (node.getRight() == null) {
                return node.getLeft();
            }

            // Case 3: Two children - replace with inorder successor
            BSTNode successor = findMinimum(node.getRight());
            node.setPatient(successor.getPatient());
            node.setRight(deleteNode(
                    node.getRight(),
                    successor.getPatient().getPatientID()
            ));
        }

        return node;
    }

    /**
     * Finds the node with the smallest patient ID in a subtree.
     */
    private BSTNode findMinimum(BSTNode node) {
        while (node.getLeft() != null) {
            node = node.getLeft();
        }
        return node;
    }

    /**
     * Displays all patients in ascending order of patient ID.
     */
    public void displayAll() {
        if (root == null) {
            System.out.println("No patients found.");
            return;
        }

        displayInOrder(root);
    }

    private void displayInOrder(BSTNode node) {
        if (node == null) {
            return;
        }

        displayInOrder(node.getLeft());
        System.out.println(node.getPatient());
        System.out.println("--------------------");
        displayInOrder(node.getRight());
    }
}
