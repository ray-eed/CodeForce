for i in range(int(input())):
    s=input()
    count=len(s)
    if count>10:
        print(s[0]+str(count-2)+s[-1])
        
    else: 
        print(s)