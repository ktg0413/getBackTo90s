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
            Node temp;
            temp.data = a;
            temp.next = nullptr;
            node = temp;
        }

        void append(Node* add){
            Node current = node;
            while(current.next != nullptr){
                current.next = current.next;
            }
            current.next = add;
        }
        
        int sizes() {
            int count = 0;
            while(node.next!= nullptr){
                count++;
                node.next = node.next;
            }
            return count;
        }

        void removeAt(int x){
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
