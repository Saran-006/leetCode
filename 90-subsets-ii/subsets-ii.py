class Solution:
    res=[]
    res_str=[]

    def bt(self,arr:list[int],n:int,l:list[int]):
        if n>len(arr):return

        if n==len(arr):
            temp=str(sorted(l))
            print(temp,self.res_str,sep=" === ")
            if temp not in self.res_str:
                self.res.append(l.copy())
                self.res_str.append(temp)
        else:
            l.append(arr[n])
            self.bt(arr,n+1,l)
            l.pop(len(l)-1)
            self.bt(arr,n+1,l)

    def subsetsWithDup(self, nums: list[int]) -> list[list[int]]:
        self.res=[]
        self.res_str=[]
        self.bt(nums,0,[])
        print(self.res_str)
        return self.res
