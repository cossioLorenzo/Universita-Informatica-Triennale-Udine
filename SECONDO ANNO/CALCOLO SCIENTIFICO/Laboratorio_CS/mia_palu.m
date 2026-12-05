function [L,U,P]=mia_palu(A)
[n,m]=size(A);
if n~=m
    error('La matrice A deve essere quadrata')
end
U=A;
L=zeros(n);
p=1:n;
for k=1:n-1
    [~,q]=max(U(p(k:n),k),[],"ComparisonMethod","abs");
    q=q+k-1;
    p([k,q])=p([q,k]);
    for i=k+1:n
        L(p(i),k)=U(p(i),k)/U(p(k),k);
        U(p(i),k:n)=U(p(i),k:n)-L(p(i),k)*U(p(k),k:n);
    end
end
P=zeros(n);
for k=1:n
    P(k,p(k))=1;
end
U=P*U;
L=P*L+eye(n);
end
