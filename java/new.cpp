#include <iostream>
#include<vector>
using namespace std;
int main()
{
    cout << "the numbers are :";
    vector<int>num(10000);
    int pos=0;
    for(int i=1;i<=9;i++){
        if(i==0||i==3||i==8){
            break;
        }
        for(int j=i;j<10;j++){
            if(j==0||j==3||j==8){
                break;
            }
            for(int k=j;k<10;k++){
                if(k==0||k==3||k==8){
                    break;
                }
                for(int p=k;p<10;p++){
                    if(p=0||p==3||p==8){
                        break;
                    }
                    int you=(1000*i)+(100*j)+(10*k)+p;
                    num[pos]=you;
                    pos++;
                }
            }
        }
    }
    for(int number:num){
        cout<<number+"  ";
    }
}