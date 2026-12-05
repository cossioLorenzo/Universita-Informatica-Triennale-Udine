function[I,err,ordine] = simpsonGeneralizzato(f,a,b,N)
l = length(N);
I = zeros(1,l);
err = zeros(1,l);
sol = integral(f,a,b);
for i = 1:l
    n = N(i);
    h = (b-a)/n;
    y = 2*sum(f(linspace(a+h,b-h,n-1))) + f(a) + f(b) + 4*sum(f(linspace(a+h/2,b-h/2,n)));
    I(i) = y*h/6;
    err(i) = abs(I(i)-sol);
end
p = polyfit(log(N), log(err), 1);
ordine = -p(1);
figure;
loglog(N,err);
title("Errore in funzione di n");
grid on;
hold on;
end