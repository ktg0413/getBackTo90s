#pragma once

class SLL
{
    private:
        struct Node{
            int data;
            Node* next;
        };
    public:
        SLL(int a){
            Node node;
            node.data = a;
            node.next = nullptr;
        }

        void append(Node head, Node* add){
            Node current = head;
            while(current.next != nullptr){
                head.next = current.next;
            }
            head.next = add;
        }
        
        void removeAt(int x){

        }

        Node* getNode(){

        }
};
