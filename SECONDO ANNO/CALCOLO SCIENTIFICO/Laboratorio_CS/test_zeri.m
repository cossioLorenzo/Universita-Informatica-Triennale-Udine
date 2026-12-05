%% parametri per i criteri di arresto
maxiter = 100;
tol = 1e-9;

%% zeri di x^2-1 con Newton

f = @(x)x^2-1;
df = @(x)2*x;

x0 = 1;
[x,niter] = newton(f,df,x0,maxiter,tol);
fprintf('metodo di Newton per %s con x0 = %d\n', func2str(f), x0)
fprintf('zero approssimato: x = %d, n. iterazioni: %d\n\n', x, niter)

x0 = 2;
[x,niter] = newton(f,df,x0,maxiter,tol);
fprintf('metodo di Newton per %s con x0 = %d\n', func2str(f), x0)
fprintf('zero approssimato: x = %d, n. iterazioni: %d\n\n', x, niter)

x0 = 0.2;
[x,niter] = newton(f,df,x0,maxiter,tol);
fprintf('metodo di Newton per %s con x0 = %d\n', func2str(f), x0)
fprintf('zero approssimato: x = %d, n. iterazioni: %d\n\n', x, niter)

x0 = -0.5;
[x,niter] = newton(f,df,x0,maxiter,tol);
fprintf('metodo di Newton per %s con x0 = %d\n', func2str(f), x0)
fprintf('zero approssimato: x = %d, n. iterazioni: %d\n\n', x, niter)

x0 = -5;
[x,niter,xhist] = newton(f,df,x0,maxiter,tol);
fprintf('metodo di Newton per %s con x0 = %d\n', func2str(f), x0)
fprintf('zero approssimato: x = %d, n. iterazioni: %d\n\n', x, niter)

%% ordine di convergenza con x0=-5

xrif = -1;
err = abs(xhist-xrif);
figure
semilogy(1:niter+1,err)
title('Errore assoluto')
xlabel('niter')
% osserviamo che l'errore decresce più che linearmente
fprintf('Stima dell''ordine di convergenza:\n')
p = log(err(2:end))./log(err(1:end-1));
disp(p)
fprintf('\n')
% l'ordine sembra essere circa 2
% confrontiamo con l'ordine 2 esatto
figure
loglog(err(1:end-1),err(2:end),'DisplayName','errore')
hold on
loglog(err,err.^2,'DisplayName','ordine 2')
title('Ordine di convergenza')
xlabel('errore_k')
ylabel('errore_{k+1}')
legend('Location','best')

%% zeri di x-e^{-x} con Newton

h = @(x)x-exp(-x);
dh = @(x)1+exp(-x);

x0 = -2;
[x,niter,xhist] = newton(h,dh,x0,maxiter,tol);
fprintf('metodo di Newton per %s con x0 = %d\n', func2str(h), x0)
fprintf('zero approssimato: x = %d, n. iterazioni: %d\n\n', x, niter)

% usiamo come soluzione di riferimento quella calcolata dalla funzione
% fzero di MATLAB, che usa una combinazione di diversi metodi
xrif = fzero(h,x0);
err = abs(xhist-xrif);
figure
semilogy(1:niter+1,err)
title('Errore assoluto')
xlabel('niter')
% osserviamo che l'errore decresce più che linearmente
fprintf('Stima dell''ordine di convergenza:\n')
p = log(err(2:end))./log(err(1:end-1));
disp(p)
fprintf('\n')
% l'ordine sembra essere circa 2
% confrontiamo con l'ordine 2 esatto
figure
loglog(err(1:end-1),err(2:end),'DisplayName','errore')
hold on
loglog(err,err.^2,'DisplayName','ordine 2')
title('Ordine di convergenza')
xlabel('errore_k')
ylabel('errore_{k+1}')
legend('Location','best')

% provare anche con altri x0

%% zeri di (x-e^{-x})^2 con Newton

f = @(x)h(x)^2;
df = @(x)2*h(x)*dh(x);

x0 = -2;
[x,niter,xhist] = newton(f,df,x0,maxiter,tol);
fprintf('metodo di Newton per %s con x0 = %d\n', func2str(f), x0)
fprintf('zero approssimato: x = %d, n. iterazioni: %d\n\n', x, niter)

xrif = fzero(h,x0); % lo zero è lo stesso di h
% fzero(f,x0) non converge: perché?
% (come è fatto il grafico? essendo f un quadrato, non cambia di segno
% nello zero, ma fzero per prima cosa cerca di localizzare lo zero tramite
% bisezione, cioè cercando un intervallo ai cui estremi la funzione cambi
% di segno, e qui non succede)
err = abs(xhist-xrif);
figure
semilogy(1:niter+1,err)
title('Errore assoluto')
xlabel('niter')
% osserviamo che l'errore decresce linearmente
fprintf('Stima dell''ordine di convergenza:\n')
p = log(err(2:end))./log(err(1:end-1));
disp(p)
fprintf('\n')
% l'ordine sembra essere circa 1
% confrontiamo con gli ordini 1 e 2 esatti
figure
loglog(err(1:end-1),err(2:end),'DisplayName','errore')
hold on
loglog(err,err.^2,'DisplayName','ordine 2')
loglog(err,err,'DisplayName','ordine 1')
title('Ordine di convergenza')
xlabel('errore_k')
ylabel('errore_{k+1}')
legend('Location','best')

% provare anche con altri x0

%% zeri di log(2/(3-x))-x^3+3 con Newton

% grafico di log(2/(3-x))=x^3-3
f1 = @(x)log(2./(3-x));
f2 = @(x)x.^3-3;
xx = linspace(-3,3,300); % il dominio è ]-\infty,3[
figure
plot(xx,f1(xx))
hold on
plot(xx,f2(xx))
% sembra esserci un unico zero nell'intervallo ]-3,3[

df1 = @(x)1/(3-x);
df2 = @(x)3*x^2;
f = @(x)f1(x)-f2(x);
df = @(x)df1(x)-df2(x);

x0 = -1.5;
[x,niter,xhist] = newton(f,df,x0,maxiter,tol);
fprintf('metodo di Newton per %s con x0 = %d\n', func2str(f), x0)
fprintf('zero approssimato: x = %d, n. iterazioni: %d\n\n', x, niter)

xrif = fzero(f,x0);
err = abs(xhist-xrif);
figure
semilogy(1:niter+1,err)
title('Errore assoluto')
xlabel('niter')
% osserviamo che l'errore decresce più che linearmente
fprintf('Stima dell''ordine di convergenza:\n')
p = log(err(2:end))./log(err(1:end-1));
disp(p)
fprintf('\n')
% l'ordine sembra essere circa 2
% confrontiamo con l'ordine 2 esatto
figure
loglog(err(1:end-1),err(2:end),'DisplayName','errore')
hold on
loglog(err,err.^2,'DisplayName','ordine 2')
title('Ordine di convergenza')
xlabel('errore_k')
ylabel('errore_{k+1}')
legend('Location','best')

% provare anche con altri x0

%% zeri di (x-e^{-x})^2 con iterazione di punto fisso

g=@(x)x-(x-exp(-x))/(1+exp(-x));

x0 = 1.2;
[x,niter,xhist] = puntofisso(g,x0,maxiter,tol);
fprintf('metodo punto fisso per %s con x0 = %d\n', func2str(f), x0)
fprintf('e funzione di iterazione %s\n', func2str(g))
fprintf('zero approssimato: x = %d, n. iterazioni: %d\n\n', x, niter)

xrif = fzero(h,x0);
err = abs(xhist-xrif);
figure
semilogy(1:niter+1,err)
title('Errore assoluto')
xlabel('niter')
% osserviamo che l'errore decresce più che linearmente
fprintf('Stima dell''ordine di convergenza:\n')
p = log(err(2:end))./log(err(1:end-1));
disp(p)
fprintf('\n')
% l'ordine sembra essere circa 2
% confrontiamo con l'ordine 2 esatto
figure
loglog(err(1:end-1),err(2:end),'DisplayName','errore')
hold on
loglog(err,err.^2,'DisplayName','ordine 2')
title('Ordine di convergenza')
xlabel('errore_k')
ylabel('errore_{k+1}')
legend('Location','best')

% perché l'ordine sembra essere 2?
%
% g è la funzione di iterazione ottenuta da quella del metodo di Newton per
% (x-e^{-x})^2 usando la metà della derivata invece che la derivata
%
% in generale tale metodo non è nemmeno convergente (esercizio: verificare)
% ma nel caso specifico di (x-e^{-x})^2 la funzione g risulta essere la
% funzione di iterazione del metodo di Newton per x-e^{-x} (esercizio:
% verificare), da cui risulta l'ordine 2

%% zeri di x-x^{1/3}-2 con iterazione di punto fisso

f = @(x)x-x.^(1/3)-2;

% grafico di f
xx = linspace(0,5,300);
figure
plot(xx,f(xx))
% sembra esserci un unico zero nell'intervallo [0,5]

% possiamo considerare tre funzioni che hanno come punto fisso lo zero di f
g1=@(x)x^(1/3)+2;
g2=@(x)(x-2)^3;
g3=@(x)(6+2*x^(1/3))/(3-x^(-2/3));
% (esercizio: verificare)

x0 = 3;
xrif = fzero(f,x0);

[x1,niter1,xhist1] = puntofisso(g1,x0,maxiter,tol);
[x2,niter2,xhist2] = puntofisso(g2,x0,maxiter,tol);
[x3,niter3,xhist3] = puntofisso(g3,x0,maxiter,tol);

fprintf('metodo punto fisso per %s con x0 = %d\n', func2str(f), x0)
fprintf('g1: funzione di iterazione %s\n', func2str(g1))
fprintf('    zero approssimato: x = %d, n. iterazioni: %d\n', x1, niter1)
fprintf('g2: funzione di iterazione %s\n', func2str(g2))
fprintf('    zero approssimato: x = %d, n. iterazioni: %d\n', x2, niter2)
fprintf('g3: funzione di iterazione %s\n', func2str(g3))
fprintf('    zero approssimato: x = %d, n. iterazioni: %d\n\n', x3, niter3)

err1 = abs(xhist1-xrif);
err2 = abs(xhist2-xrif);
err3 = abs(xhist3-xrif);
figure
subplot(1,3,1) % figura composta da più grafici affiancati (vedi help)
semilogy(1:niter1+1,err1)
xlabel('niter')
title('Errore assoluto per g1')
subplot(1,3,2)
semilogy(1:niter2+1,err2)
xlabel('niter')
title('Errore assoluto per g2')
subplot(1,3,3)
semilogy(1:niter3+1,err3)
xlabel('niter')
title('Errore assoluto per g3')

% osserviamo che nel caso di g1 l'errore decresce linearmente,
% nel caso di g2 l'errore cresce e il metodo non converge,
% nel caso di g3 l'errore decresce più che linearmente

fprintf('Stima dell''ordine di convergenza:\n')
fprintf('\ng1:\n')
p1 = log(err1(2:end))./log(err1(1:end-1));
p3 = log(err3(2:end))./log(err3(1:end-1));
disp(p1)
fprintf('\ng3:\n')
disp(p3)
fprintf('\n')
% l'ordine sembra essere circa 1 per g1 e 2 per g3
% confrontiamo con gli ordini 1 e 2 esatti
figure
loglog(err1(1:end-1),err1(2:end),'DisplayName','errore per g1')
hold on
loglog(err3(1:end-1),err3(2:end),'DisplayName','errore per g3')
loglog(err1,err1,'DisplayName','ordine 1')
loglog(err3,err3.^2,'DisplayName','ordine 2')
title('Ordine di convergenza')
xlabel('errore_k')
ylabel('errore_{k+1}')
legend('Location','best')

% perché si hanno queste proprietà di (non) convergenza?

dg1=@(x)1/3*x^(-2/3);
dg2=@(x)3*(x-2)^2;
dg3=@(x)((2/3*x^(-2/3))*(3-x^(-2/3))-(6+2*x^(1/3))*(2/3*x^(-5/3)))/(3-x^(-2/3))^2;

fprintf('Derivate delle funzioni di iterazione calcolate nel punto fisso x:\n')
fprintf('g1''(x) = %d, g2''(x) = %d, g3''(x) = %d\n',dg1(xrif),dg2(xrif),dg3(xrif))
