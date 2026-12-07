# Definition for a binary tree node.
# class TreeNode(object):
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution(object):

    res=[]
    mh=-1
    def bt(self,node,h):
        # print(h,mh)
        if h>self.mh:
            self.res.append(node.val)
            self.mh+=1
        if not node.right is None:self.bt(node.right,h+1) 
        if not node.left is None:self.bt(node.left,h+1) 

    def rightSideView(self, root):
        self.res=[]
        self.mh=-1
        if not root is None:self.bt(root,0)
        return self.res
        

        