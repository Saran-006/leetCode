# Definition for singly-linked list.
# class ListNode(object):
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution(object):
    def swapPairs(self, head):
        if head==None or head.next==None:
            return head

        """
        :type head: Optional[ListNode]
        :rtype: Optional[ListNode]
        """
        prev=None
        slow=head
        fast=head.next
        head=fast
        i=0
        while not fast is None:
            print(slow.val,"->",slow.next.val,"-",fast.val)
            temp=fast.next
            fast.next=slow
            slow.next=temp
            if not prev is  None:
                prev.next=fast
                prev=slow
            else:prev=slow
            if not slow.next is None:
                slow=slow.next
                if not slow.next is None:
                    fast=slow.next
                else:break
            else:break
        return head