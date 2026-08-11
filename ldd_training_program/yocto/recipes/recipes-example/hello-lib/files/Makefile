CC = gcc
CFLAGS = -Wall

all: hello

hello.o: hello.c
	$(CC) $(CFLAGS) -c hello.c

main.o: main.c
	$(CC) $(CFLAGS) -c main.c

hello: main.o hello.o
	$(CC) main.o hello.o -o hello

clean:
	rm -f *.o hello
