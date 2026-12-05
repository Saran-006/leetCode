/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {

    public static void dip(ListNode node){
        if (node!=null){
            System.out.print(node.val+"->");
            dip(node.next);
        }
        else{
            System.out.println("null");
        }
    }

    public static ListNode rev(ListNode self,ListNode head,int k){
        // dip(self);
        
        // System.out.println(head+" -> "+self);
        if (k>0 && head!=null){
            ListNode temp=head;
            head=head.next;
            temp.next=self;
            return rev(temp,head,k-1);
        }
        return self;
    }

    public static ListNode[] reverse(ListNode head,int k){
        int t=k;
        ListNode iter=head;
        while(iter!=null && k>0){
            iter=iter.next;
            k-=1;
        }
        // if (iter!=null)
        // System.out.println("Iter stopped at "+iter.val);

        if (k==0){
            return new ListNode[]{rev(null,head,t),iter};
        }
        return new ListNode[]{head,null};
    }

    public ListNode reverseKGroup(ListNode head, int k) {

        List<ListNode> g=new ArrayList<>();
        while(head!=null){

            // System.out.println("Called reverse with node "+head.val);
            ListNode[] temp=reverse(head,k);

            // dip(temp[0]);

            g.add(temp[0]);

            head=temp[1];

        }

        ListNode res=g.get(0);
        ListNode temp=g.get(0);

        for(int i=1;i<g.size();i++){
            int x=k;

            while(temp.next!=null && x>0){
                temp=temp.next;
                x-=1;
            }
            temp.next=g.get(i);

        }
        // temp.next=null;

        return res;

    }

}