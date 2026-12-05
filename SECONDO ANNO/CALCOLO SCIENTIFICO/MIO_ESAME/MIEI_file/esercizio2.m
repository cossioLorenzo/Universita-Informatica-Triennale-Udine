%Lorenzo Cossio 172843
n = 6;
m = 5;
A = zeros(n);
A(1,1:end) = A(1,1:end) + [n:-1:1];
for i=2:n 
    c = n-i+1:-1:1;
    A(i,i:n) = (A(i,i:n)+c)/(n-i+2);
end
B = zeros(m,n);
for i=1:m 
    for j=1:n
        B(i,j) = 1/(i+j+1);
    end
end
Am = A(1:m,1:m);
M = zeros(n+m,n+m);
M(1:n,1:n) = A;
M(n+1:end,1:n) = B;
M(n+1:end,n+1:end) = Am
x = (1:11)';
b = M*x
%sostituzione all'indietro
x_trov = zeros(n+m,1);
%%sol da 1 fino a n
x_trov(n) = b(n)/M(n,n);
for i=n-1:-1:1
    x_trov(i) = (b(i) - M(i,i+1:n)*x_trov(i+1:n))/M(i,i);
end
%sol da n+1:n+m
x_trov(end) = (b(end)-M(end,1:n)*x_trov(1:n))/M(end,end);
for i=n+m-1:-1:n+1 
    x_trov(i) = (b(i)-M(i,1:n)*x_trov(1:n)-M(i,i+1:end)*x_trov(i+1:end))/M(i,i);
end

y = zeros(n+m,1);
sol_esatta = ones(n+m,1);
b2 = M*M*sol_esatta;
%calcolo y(righe 39-50) con il metodo precedentemente illustrato:
%My = b2
%....
%sostituzione all'indietro

%%sol da 1 fino a n
y(n) = b2(n)/M(n,n);
for i=n-1:-1:1
    y(i) = (b2(i) - M(i,i+1:n)*y(i+1:n))/M(i,i);
end
%sol da n+1:n+m
y(end) = (b2(end)-M(end,1:n)*y(1:n))/M(end,end);
for i=n+m-1:-1:n+1 
    y(i) = (b2(i)-M(i,1:n)*y(1:n)-M(i,i+1:end)*y(i+1:end))/M(i,i);
end

%....
%Risolvo Mx2 = y sempre con lo stesso metodo
x2 = zeros(n+m,1);
%%sol da 1 fino a n
x2(n) = y(n)/M(n,n);
for i=n-1:-1:1
    x2(i) = (y(i) - M(i,i+1:n)*x2(i+1:n))/M(i,i);
end
%sol da n+1:n+m
x2(end) = (y(end)-M(end,1:n)*x2(1:n))/M(end,end);
for i=n+m-1:-1:n+1 
    x2(i) = (y(i)-M(i,1:n)*x2(1:n)-M(i,i+1:end)*x2(i+1:end))/M(i,i);
end