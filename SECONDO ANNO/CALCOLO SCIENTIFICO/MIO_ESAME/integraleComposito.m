% 2/3*f(1/4)-1/3*f(1/2)+2/3*f(3/4)
function[I,ordine] = integraleComposito(g,a,b,n) %a,b=0,1
I = zeros(1,length(n));
esatto = integral(g,a,b);
for i=1:length(n)
    h = (b-a)/n(i);
    w1 = g(1/4*h:h:b-h*3/4);
    w2 = g(1/2*h:h:b-h*1/2);
    w3 = g(3/4*h:h:b-h*1/4);
    I(i) = h * (2/3*(sum(w1)) -1/3*(sum(w2))+2/3 *(sum(w3)));
end
    p = polyfit(log(n),log(esatto-I),1);
    ordine = -p(1);
end