function[I] = integraleComposito(g,a,b,n) %a,b=0,1
    h = (b-a)/n;
    w1 = g(1/4*h:h:b-h*3/4);
    w2 = g(1/2*h:h:b-h*1/2);
    w3 = g(3/4*h:h:b-h*1/4);
    I = 2/3*(sum(w1)) -1/3*(sum(w2))+2/3 *(sum(w3));
    
end