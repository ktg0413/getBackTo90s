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
        SLL(int a){
            node.data = a;
            node.next = nullptr;
        }

        void append(Node* add){
            Node current = node;
            while(current.next != nullptr){
                node.next = current.next;
            }
            node.next = add;
        }
        
        int size() {
            int count = 0;
            while(node.next!= nullptr){
                count++;
            }
            return count;
        }

        void removeAt(int x){
            Node current = node;
            for(int i = 0; i < x; i++){
                node.next = current.next;
            }
            
        }

        Node* getNode(){

        }
};
