#include<stdio.h>
#include<stdlib.h>
#include<sys/types.h>
#include<sys/socket.h>
#include<netinet/in.h>
#include<arpa/inet.h>
#include<unistd.h>

int main(int argc,char* argv[])
{
    int sid,sid1,rval;
    struct sockaddr_in s,c;
    char buffer[20];
    socklen_t clen;

    system("clear");

    if(argc<3)
    {
        printf("\nUSAGE : %s IP_ADDRESS PORT#\n",argv[0]);
        exit(0);
    }

    sid=socket(AF_INET,SOCK_STREAM,0);

    if(sid==-1)
    {
        perror("SOCK-CRE-ERR:");
        exit(1);
    }

    s.sin_family=AF_INET;
    s.sin_addr.s_addr=inet_addr(argv[1]);
    s.sin_port=htons(atoi(argv[2]));

    rval=bind(sid,(struct sockaddr*)&s,sizeof(s));

    if(rval==-1)
    {
        perror("BIND-ERR:");
        close(sid);
        exit(1);
    }

    rval=listen(sid,5);

    if(rval==-1)
    {
        perror("LISTEN-ERR:");
        close(sid);
        exit(1);
    }

    /* Iterative Server */

    while(1)
    {
        printf("\nWaiting for client...\n");

        clen=sizeof(c);

        sid1=accept(sid,(struct sockaddr*)&c,&clen);

        if(sid1==-1)
        {
            perror("ACCEPT-ERR:");
            continue;
        }

        printf("\nClient connected\n");

        rval=recv(sid1,buffer,sizeof(buffer),0);

        if(rval<=0)
        {
            if(rval==-1)
                perror("MSG-RCV-ERR:");

            close(sid1);
            continue;
        }

        printf("\nClient request is %.*s\n",rval,buffer);

        rval=send(sid1,buffer,rval,MSG_NOSIGNAL);

        if(rval==-1)
        {
            perror("MSG-SND-ERR:");
        }
        else
        {
            printf("\nResponse sent\n");
        }

        close(sid1);
    }

    return 0;
}
/*gcc client.c -o client
./client 127.0.0.1 5000

gcc server.c -o server
./server 127.0.0.1 5000*/