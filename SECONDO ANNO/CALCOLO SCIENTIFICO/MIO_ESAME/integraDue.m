function[I,n, hist,ordine] = integraDue(g,a,b)
RelTol = 1e-8;
errore = RelTol+1;
errHist = NaN(1,30);
n=2;
hist = NaN(1,30);
hist(1) = 2/3 * g(1/4) - 1/3 * g(1/2) +2/3*g(3/4);
while errore >= RelTol
    h = (b-a)/n;
    w1 = g(1/4*h:h:b-h*3/4);
    w2 = g(1/2*h:h:b-h*1/2);
    w3 = g(3/4*h:h:b-h*1/4);
    I = h*(2/3*(sum(w1)) -1/3*(sum(w2))+2/3 *(sum(w3)));
    hist(n) = I;
    errore = abs(hist(n)-hist(n-1))/abs(hist(n-1));
    errHist(n-1) = errore*abs(hist(n-1));
    n = n+1;
end
esatto = integral(g,a,b);
errHist = errHist(1:n-2);
n=n-1;
hist = hist(1:n); 
p = polyfit(log([1:n]), log(abs(esatto-hist)),1);
ordine = -p(1) ;
end


%qr
[Q,R] = qr(A);
%Q è m*m R m*n
b = Q' * val_perturbati;


