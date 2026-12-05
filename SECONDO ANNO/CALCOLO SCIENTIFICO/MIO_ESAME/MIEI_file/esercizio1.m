%Lorenzo Cossio 172843
function [xa,pa,xb,pb] = esercizio1(kmax)
AbsTol = 1e-8;
RelTol = 1e-10;
h = @(x)log(x) - x + 2; %
f = @(x) (log(x)-x+2).^2;
dh = @(x) 1./x - 1; %ho messo il piu al posto del meno
df = @(x) 2.*(log(x)-x+2)*(1./x - 1);  %ho messo il piu al posto del meno
punti = linspace(0.01,10,1000);
figure;
plot(punti,f(punti));
hold on;
grid on;
plot(punti,h(punti));


[x1,p1] = newtonAbs(f,df,0.25,kmax,AbsTol);
[x2,p2] = newtonAbs(h,dh,0.25,kmax,AbsTol);
xa = [x1 x2];
%errore relativo
[x3,p3] = newtonRel(f,df,2,kmax,RelTol);
[x4,p4] = newtonRel(h,dh,2,kmax,RelTol);
xb = [x3 x4];
pa = [p1 p3];
pb = [p2 p4];
end