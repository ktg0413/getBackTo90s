#pragma once

class SLL
{
    private:
        struct Node{
            int data;
            Node* next;
        };

        Node node;

    public:
        SLL(int a){ // I think I need to understand what is constructor
            Node temp;
            temp.data = a;
            temp.next = nullptr;
            node = temp;
        }

        void append(Node* add){ // need to add original node into parameter
            Node current = node;
            while(current.next != nullptr){
                current.next = current.next;
            }
            current.next = add;
        }
        
        int sizes() { // also here
            int count = 0;
            while(node.next!= nullptr){
                count++;
                node.next = node.next;
            }
            return count;
        }

        void removeAt(int x){ // and here too
            Node current = node;
            for(int i = 0; i < x; i++){
                current.next = current.next;
            }
            
        }

        Node* getNode(){
            Node current = node;
            for(int i = 0; i < sizes(); i++){
                current.next = current.next;
            }
            return current.next;
        }
};
